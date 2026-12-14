import { executeOperations, loadDefaultOperations } from '../../../shared/api/client.js'

const ENDPOINT = '/api/linkedlist/execute'
const DEFAULT_OPERATIONS_ENDPOINT = '/api/linkedlist/getAllOperations'


export function executeLinkedListOperations(operations) {
  return executeOperations(ENDPOINT, operations)
}

export function fetchDefaultOperations() {
  return loadDefaultOperations(DEFAULT_OPERATIONS_ENDPOINT)
}
