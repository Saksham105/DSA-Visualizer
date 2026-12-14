import { executeOperations, loadDefaultOperations } from '../../../shared/api/client.js'

const ENDPOINT = '/api/queue/execute'
const DEFAULT_OPERATIONS_ENDPOINT = '/api/queue/getAllOperations'


export function executeQueueOperations(operations) {
  return executeOperations(ENDPOINT, operations)
}

export function fetchDefaultOperations() {
  return loadDefaultOperations(DEFAULT_OPERATIONS_ENDPOINT)
}
