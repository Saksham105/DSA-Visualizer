import { executeOperations, loadDefaultOperations } from '../../../shared/api/client.js'

const ENDPOINT = '/api/stack/execute'
const DEFAULT_OPERATIONS_ENDPOINT = '/api/stack/getAllOperations'


export function executeStackOperations(operations) {
  return executeOperations(ENDPOINT, operations)
}

export function fetchDefaultOperations() {
  return loadDefaultOperations(DEFAULT_OPERATIONS_ENDPOINT)
}
